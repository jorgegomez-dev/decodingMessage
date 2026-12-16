import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class main {

    //Link where we will find the table
    private static final String URL = "https://docs.google.com/document/d/e/2PACX-1vSvM5gDlNvt7npYHhp_XfsJvuntUhq184By5xO_pA4b_gCWeXb6dM6ZxwN8rE6S4ghUsCj2VKR21oEP/pub";


    public static void main(String[] args) {

        Document document;
        try {
            document = Jsoup.connect(URL)
                    .timeout(10000)
                    .get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // variables for grid
        int maxX = 0;
        int maxY = 0;

        Elements rows = document.select("table tr"); // search all 'tr' elements in 'table' element

        for (Element row : rows) {

            Elements cells = row.select("td");

            if (cells.size() < 3) { //cause are 3 columns (x - character - y) and Java count 0,1,2
                continue;
            }

            try {
                int x = Integer.parseInt(cells.get(0).text().trim()); // parse cell of column 0 (x column)
                int y = Integer.parseInt(cells.get(2).text().trim()); // parse cell of column 2 (y column)

                maxX = Math.max(maxX, x);
                maxY = Math.max(maxY, y);

            } catch (Exception e) {}
        }

        // Create 2d grid
        String[][] grid = new String[maxX + 1][maxY + 1];

        for (int y = 0; y <= maxY; y++) {
            for (int x = 0; x <= maxX; x++ ){
                grid[x][y] = " ";
            }
        }

        // load the chars
        for (Element row : rows){
            Elements cells = row.select("td");

            if (cells.size() < 3) {
                continue;
            }

            try {
                int x = Integer.parseInt(cells.get(0).text().trim());
                String character = cells.get(1).text().trim();
                int y = Integer.parseInt(cells.get(2).text().trim());

                grid[x][y] = character;

            } catch (Exception e) {}
        }

        // Print grid in console to discover de secret message
        for (int y = maxY; y >= 0; y--){
            for (int x = 0; x <= maxX; x++){
                System.out.print(grid[x][y]);
            }
            System.out.println();
        }
    }
}
