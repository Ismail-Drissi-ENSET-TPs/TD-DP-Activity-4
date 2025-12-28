public class FiltreStandard implements FiltreStrategy {
    @Override
    public int[] filter(int[] data) {
        System.out.println("Applying standard filter...");
        return data; // Replace with actual filtering logic
    }
}