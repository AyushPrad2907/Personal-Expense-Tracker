import java.io.File;

public class StoragePaths {
    private static final String DATA_DIR_NAME = "data";
    private static final String USERS_FILE_NAME = "users.txt";

    private static File getProjectRoot() {
        File cwd = new File(System.getProperty("user.dir"));
        if ("src".equalsIgnoreCase(cwd.getName())) {
            File parent = cwd.getParentFile();
            if (parent != null) return parent;
        }
        return cwd;
    }

    public static File getDataDirectory() {
        return new File(getProjectRoot(), DATA_DIR_NAME);
    }

    public static void ensureDataDirectoryExists() {
        File dir = getDataDirectory();
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public static File getUsersFile() {
        ensureDataDirectoryExists();
        return new File(getDataDirectory(), USERS_FILE_NAME);
    }

    public static File getUserDataFile(String username) {
        ensureDataDirectoryExists();
        return new File(getDataDirectory(), username + "_data.txt");
    }
}