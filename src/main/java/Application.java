import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        ImageProcessor processor = new ImageProcessor();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter filter type (Standard, Advanced, NonStandard):");
        String filterType = scanner.nextLine();

        if ("Standard".equalsIgnoreCase(filterType)) {
            processor.setFiltre(new FiltreStandard());
        } else if ("Advanced".equalsIgnoreCase(filterType)) {
            processor.setFiltre(new FiltreAvance());
        } else if ("NonStandard".equalsIgnoreCase(filterType)) {
            processor.setFiltre(new FiltreAdapter(new ImplNonStandard()));
        } else {
            System.out.println("Unknown filter type.");
            return;
        }

        System.out.println("Enter compression type (ZIP, JPEG):");
        String compressionType = scanner.nextLine();

        Compresseur compresseur;
        if ("ZIP".equalsIgnoreCase(compressionType)) {
            compresseur = new CompresseurZIP();
        } else if ("JPEG".equalsIgnoreCase(compressionType)) {
            compresseur = new CompresseurJPEG();
        } else {
            System.out.println("Unknown compression type.");
            return;
        }

        int[] image = {1, 2, 3, 4, 5}; // Example image data
        int[] filteredImage = processor.filter(image);
        int[] compressedImage = processor.compresser(compresseur, filteredImage);

        System.out.println("Processing complete.");
    }
}