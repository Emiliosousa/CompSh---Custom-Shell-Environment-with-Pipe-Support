!"ls"! | store in res: program
  res | stdout # send ls stdout to stdout
  res & stdout # send ls stderr to stdout
  res ? stdout # send ls exit value to stdout