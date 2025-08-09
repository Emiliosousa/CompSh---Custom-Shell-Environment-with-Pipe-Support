import static java.lang.System.*;
import java.util.*;
import java.io.*;

public class Pipe {

    public static void main(String[] args) {
        if (args.length < 1) {
            err.println("Usage: java Pipe <cmd1> [args1] -- <cmd2> [args2] -- ...");
            exit(1);
        }

        // Parse commands separated by "--"
        List<List<String>> commands = new ArrayList<>();
        List<String> currentCmd = new ArrayList<>();
        for (String arg : args) {
            if (arg.equals("--")) {
                if (!currentCmd.isEmpty()) {
                    commands.add(currentCmd);
                    currentCmd = new ArrayList<>();
                }
            } else {
                currentCmd.add(arg);
            }
        }
        if (!currentCmd.isEmpty()) {
            commands.add(currentCmd);
        }
        if (commands.isEmpty()) {
            err.println("No commands provided");
            exit(1);
        }

        try {
            List<Process> processes = new ArrayList<>();
            // Set up the first process
            ProcessBuilder pb = new ProcessBuilder(commands.get(0));
            pb.redirectInput(ProcessBuilder.Redirect.INHERIT); // Input from system stdin
            if (commands.size() == 1) {
                pb.redirectOutput(ProcessBuilder.Redirect.INHERIT); // Output to system stdout
                pb.redirectError(ProcessBuilder.Redirect.INHERIT);  // Errors to system stderr
            } else {
                pb.redirectOutput(ProcessBuilder.Redirect.PIPE); // Pipe to the next command
            }
            Process p = pb.start();
            processes.add(p);

            // Set up pipes between commands
            for (int i = 1; i < commands.size(); i++) {
                ProcessBuilder pbNext = new ProcessBuilder(commands.get(i));
                if (i == commands.size() - 1) {
                    pbNext.redirectOutput(ProcessBuilder.Redirect.INHERIT); // Final output to stdout
                    pbNext.redirectError(ProcessBuilder.Redirect.INHERIT);  // Final errors to stderr
                } else {
                    pbNext.redirectOutput(ProcessBuilder.Redirect.PIPE); // Continue the chain
                }
                Process nextP = pbNext.start();
                processes.add(nextP);

                // Copy output from the previous process to the input of the next
                Process currentP = p; // Create a copy of p
                new Thread(() -> {
                    try (InputStream is = currentP.getInputStream();
                         OutputStream os = nextP.getOutputStream()) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = is.read(buffer)) != -1) {
                            os.write(buffer, 0, bytesRead);
                        }
                        os.flush();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }).start();

                p = nextP; // Move to the next process
            }

            // Wait for the last process to complete
            int exitValue = p.waitFor();
            out.println("Exit value: " + exitValue);

        } catch (IOException e) {
            err.println("IOException occurred:");
            e.printStackTrace();
        } catch (InterruptedException e) {
            err.println("InterruptedException occurred:");
            e.printStackTrace();
        }
    }
}