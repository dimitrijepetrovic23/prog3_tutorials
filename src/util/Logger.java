package util;

import java.text.SimpleDateFormat;


public class Logger {

    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";
    private static final String CYAN = "\u001B[36m";
    private static final String RESET = "\u001B[0m";

    private static final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private enum LogLevel{
        Error,
        Warn,
        Debug,
        Info
    }
    /*
    Static lets us run the method from anywhere without having to create an instance of the class.
    */
    private static void log(String message, LogLevel level){
        String dateTime = format.format(System.currentTimeMillis());
        String name = Thread.currentThread().getName();

        String messagePrefix = "[" + dateTime + "][" + name + "][" + level + "] ";

        switch (level){
            case Error -> messagePrefix = RED + messagePrefix + RESET;
            case Warn -> messagePrefix = YELLOW + messagePrefix + RESET;
            case Info -> messagePrefix = GREEN + messagePrefix + RESET;
            case Debug -> messagePrefix = CYAN + messagePrefix + RESET;
        }

        System.out.println(messagePrefix+message);
    }
    public static void error(String message){ log(message,LogLevel.Error);}
    public static void warn(String message){ log(message,LogLevel.Warn);}
    public static void info(String message){ log(message,LogLevel.Info);}
    public static void debug(String message){ log(message,LogLevel.Debug);}
}
