package org;

public class Main {

    public static void main(String[] args) {
        Crawler crawler = new Crawler();
        if(args.length > 0) {
            System.out.println("command line arguments are " + args[0]);
            String argsString = argsToString(args);
            crawler.mainSearch(argsString, null);
        }
    }

    public static String argsToString(String[] args) {
        StringBuilder sb = new StringBuilder();
        for(String arg: args) {
            sb.append(arg);
        }
        return sb.toString();
    }
}
