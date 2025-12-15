import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class ReadingFromFile {
    private int id;
    private String name;
    private int waterCountDay;
    private int waterCountNight;
    private int gasCount;
    private int electroCountDay;
    private int electroCountNight;

    ReadingFromFile(int id, String name, int waterCountDay, int waterCountNight, int gasCount, int electroCountDay, int electroCountNight) {
        this.id = id;
        this.name = name;
        this.waterCountDay = waterCountDay;
        this.waterCountNight = waterCountNight;
        this.gasCount = gasCount;
        this.electroCountDay = electroCountDay;
        this.electroCountNight = electroCountNight;
    }
}

public static void main(String[] args) throws IOException {
    try (Scanner scanner = new Scanner(System.in)) {
        String filePath = scanner.nextLine();
        int maxIntake = scanner.nextInt();
        File file = new File(filePath);
        File file1 = new File("fileTest.txt");
        PrintWriter pw = new PrintWriter(file1);
        try (Scanner scanner1 = new Scanner(file)) {
            scanner1.nextLine();
            while (scanner1.hasNextLine()) {
                String line = scanner1.nextLine();
                String[] parts = line.split("\\|");
                try {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int waterCountDay = Integer.parseInt(parts[2]);
                    int waterCountNight = Integer.parseInt(parts[3]);
                    int gasCount = Integer.parseInt(parts[4]);
                    int electroCountDay = Integer.parseInt(parts[5]);
                    int electroCountNight = Integer.parseInt(parts[6]);
                    int totalWater = waterCountDay + waterCountNight;
                    int totalElectro = electroCountDay + electroCountNight;
                    if (maxIntake > totalWater && maxIntake > gasCount && maxIntake > totalElectro) {
                        pw.println(line);
                    }
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        pw.flush();
    }
}
