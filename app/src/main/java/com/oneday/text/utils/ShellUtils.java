package com.oneday.text.utils;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public final class ShellUtils {
    private static final String LINE_SEP = System.getProperty("line.separator");

    public static class CommandResult {
        public String errorMsg;
        public int result;
        public String successMsg;

        public CommandResult(int i, String str, String str2) {
            this.result = i;
            this.successMsg = str;
            this.errorMsg = str2;
        }

        public String toString() {
            return "result: " + this.result + "\nsuccessMsg: " + this.successMsg + "\nerrorMsg: " + this.errorMsg;
        }
    }

    private ShellUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static CommandResult execCmd(String str, boolean z) {
        return execCmd(new String[]{str}, z, true);
    }

    public static CommandResult execCmd(String str, boolean z, boolean z2) {
        return execCmd(new String[]{str}, z, z2);
    }

    public static CommandResult execCmd(List<String> list, boolean z) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    public static CommandResult execCmd(List<String> list, boolean z, boolean z2) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
    }

    public static CommandResult execCmd(String[] strArr, boolean z) {
        return execCmd(strArr, z, true);
    }

    public static CommandResult execCmd(String[] strArr, boolean z, boolean z2) throws Throwable {
        Process processExec;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        BufferedReader bufferedReader4;
        ?? r10;
        ?? r12;
        DataOutputStream dataOutputStream;
        int iWaitFor = -1;
        if (strArr == null || strArr.length == 0) {
            return new CommandResult(-1, "", "");
        }
        DataOutputStream dataOutputStream2 = null;
        BufferedReader bufferedReader5 = null;
        dataOutputStream2 = null;
        try {
            processExec = Runtime.getRuntime().exec(z ? "su" : "sh");
        } catch (Exception e) {
            e = e;
            processExec = null;
            bufferedReader2 = null;
        } catch (Throwable th) {
            th = th;
            processExec = null;
            bufferedReader = null;
        }
        try {
            dataOutputStream = new DataOutputStream(processExec.getOutputStream());
        } catch (Exception e2) {
            e = e2;
            bufferedReader2 = null;
            bufferedReader4 = bufferedReader2;
            bufferedReader = bufferedReader4;
            bufferedReader3 = bufferedReader;
            try {
                e.printStackTrace();
                if (dataOutputStream2 != null) {
                    try {
                        dataOutputStream2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (processExec != null) {
                    processExec.destroy();
                }
                r10 = bufferedReader2;
                r12 = bufferedReader4;
                return new CommandResult(iWaitFor, r10 == 0 ? "" : r10.toString(), r12 != 0 ? r12.toString() : "");
            } catch (Throwable th2) {
                th = th2;
                if (dataOutputStream2 != null) {
                    try {
                        dataOutputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                if (processExec == null) {
                    throw th;
                }
                processExec.destroy();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            bufferedReader3 = bufferedReader;
            if (dataOutputStream2 != null) {
            }
            if (bufferedReader != null) {
            }
            if (bufferedReader3 != null) {
            }
            if (processExec == null) {
            }
        }
        try {
            try {
                for (String str : strArr) {
                    if (str != null) {
                        dataOutputStream.write(str.getBytes());
                        dataOutputStream.writeBytes(LINE_SEP);
                        dataOutputStream.flush();
                    }
                }
                dataOutputStream.writeBytes("exit" + LINE_SEP);
                dataOutputStream.flush();
                iWaitFor = processExec.waitFor();
                if (z2) {
                    ?? sb = new StringBuilder();
                    try {
                        ?? sb2 = new StringBuilder();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), "UTF-8"));
                            try {
                                bufferedReader3 = new BufferedReader(new InputStreamReader(processExec.getErrorStream(), "UTF-8"));
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line != null) {
                                        sb.append(line);
                                        while (true) {
                                            String line2 = bufferedReader.readLine();
                                            if (line2 == null) {
                                                break;
                                            }
                                            sb.append(LINE_SEP);
                                            sb.append(line2);
                                        }
                                    }
                                    String line3 = bufferedReader3.readLine();
                                    if (line3 != null) {
                                        sb2.append(line3);
                                        while (true) {
                                            String line4 = bufferedReader3.readLine();
                                            if (line4 == null) {
                                                break;
                                            }
                                            sb2.append(LINE_SEP);
                                            sb2.append(line4);
                                        }
                                    }
                                    bufferedReader5 = bufferedReader;
                                    r10 = sb;
                                    r12 = sb2;
                                } catch (Exception e9) {
                                    e = e9;
                                    dataOutputStream2 = dataOutputStream;
                                    bufferedReader2 = sb;
                                    e = e;
                                    bufferedReader4 = sb2;
                                    e.printStackTrace();
                                    if (dataOutputStream2 != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                    if (bufferedReader3 != null) {
                                    }
                                    if (processExec != null) {
                                    }
                                    r10 = bufferedReader2;
                                    r12 = bufferedReader4;
                                    return new CommandResult(iWaitFor, r10 == 0 ? "" : r10.toString(), r12 != 0 ? r12.toString() : "");
                                } catch (Throwable th4) {
                                    th = th4;
                                    dataOutputStream2 = dataOutputStream;
                                    if (dataOutputStream2 != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                    if (bufferedReader3 != null) {
                                    }
                                    if (processExec == null) {
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                bufferedReader3 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                bufferedReader3 = null;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            bufferedReader = null;
                            bufferedReader3 = null;
                        }
                    } catch (Exception e12) {
                        bufferedReader4 = null;
                        bufferedReader = null;
                        bufferedReader3 = null;
                        dataOutputStream2 = dataOutputStream;
                        bufferedReader2 = sb;
                        e = e12;
                    }
                } else {
                    r10 = 0;
                    r12 = 0;
                    bufferedReader3 = null;
                }
                try {
                    dataOutputStream.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                if (bufferedReader5 != null) {
                    try {
                        bufferedReader5.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                if (processExec != null) {
                    processExec.destroy();
                }
            } catch (Exception e16) {
                e = e16;
                bufferedReader2 = null;
                bufferedReader4 = null;
                bufferedReader = null;
                bufferedReader3 = null;
                dataOutputStream2 = dataOutputStream;
            }
            return new CommandResult(iWaitFor, r10 == 0 ? "" : r10.toString(), r12 != 0 ? r12.toString() : "");
        } catch (Throwable th6) {
            th = th6;
            bufferedReader = null;
            bufferedReader3 = null;
        }
    }
}
