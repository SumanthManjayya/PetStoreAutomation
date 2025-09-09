package api.utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    String path = System.getProperty("user.dir") + "\\testdata\\user_data.xlsx";
    String sheetName = "Sheet1";

    // -------------------- All Data --------------------
    @DataProvider(name = "AllUserData")
    public String[][] getAllUserData() throws IOException {
        ExcelUtils xl = new ExcelUtils(path);

        int rowCount = xl.getRowCount(sheetName);
        int cellCount = xl.getCellCount(sheetName, 0);

        String[][] data = new String[rowCount - 1][cellCount]; // -1 to skip header

        for (int i = 1; i < rowCount; i++) { // start from row 1 (skip header)
            for (int j = 0; j < cellCount; j++) {
                data[i - 1][j] = xl.getCellData(sheetName, i, j);
            }
        }
        return data;
    }

    // -------------------- Individual Fields --------------------
    @DataProvider(name = "UserIDs")
    public String[] getUserIDs() throws IOException {
        return getColumnData(0); // column 0 -> UserID
    }

    @DataProvider(name = "UserNames")
    public String[] getUserNames() throws IOException {
        return getColumnData(1); // column 1 -> UserName
    }

    @DataProvider(name = "FirstNames")
    public String[] getFirstNames() throws IOException {
        return getColumnData(2);
    }

    @DataProvider(name = "LastNames")
    public String[] getLastNames() throws IOException {
        return getColumnData(3);
    }

    @DataProvider(name = "Emails")
    public String[] getEmails() throws IOException {
        return getColumnData(4);
    }

    @DataProvider(name = "Passwords")
    public String[] getPasswords() throws IOException {
        return getColumnData(5);
    }

    @DataProvider(name = "Phones")
    public String[] getPhones() throws IOException {
        return getColumnData(6);
    }

    // -------------------- Helper Method --------------------
    private String[] getColumnData(int colIndex) throws IOException {
        ExcelUtils xl = new ExcelUtils(path);

        int rowCount = xl.getRowCount(sheetName);
        String[] data = new String[rowCount - 1]; // skip header

        for (int i = 1; i < rowCount; i++) {
            data[i - 1] = xl.getCellData(sheetName, i, colIndex);
        }
        return data;
    }
}
