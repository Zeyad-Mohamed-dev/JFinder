package org;

import java.io.File;
import java.util.ArrayList;

public class Crawler {


    public String mainSearch(String args, String inputDir) {
           String dir = inputDir;
            if(inputDir == null) dir = System.getProperty("user.dir");
            return "String";
    }

    public String goBackOneTime(String path) {
        return path.substring(0, path.length() - 1);
    }

    public void searchInCurrentDir(String path) {
        ArrayList<File> files = new ArrayList<>();
    }
}
