package dieroller;
public class DieRoller {
    public static void main(String[] args) {
        int rollCount = 0;
        int oneCount = 0, twoCount = 0, threeCount = 0, fourCount = 0, fiveCount = 0, sixCount = 0;
        while (rollCount < 20) {
            double random = Math.random(); 
            int dieFace = (int) (random * 6) + 1; 
            if (dieFace == 1) {
                oneCount++;
            } else if (dieFace == 2) {
                twoCount++;
            } else if (dieFace == 3) {
                threeCount++;
            } else if (dieFace == 4) {
                fourCount++;
            } else if (dieFace == 5) {
                fiveCount++;
            } else if (dieFace == 6) {
                sixCount++;
            }
            rollCount++;
        }
        System.out.println("Die Roll Results (20 rolls):");
        System.out.println("Face 1: " + oneCount + " times");
        System.out.println("Face 2: " + twoCount + " times");
        System.out.println("Face 3: " + threeCount + " times");
        System.out.println("Face 4: " + fourCount + " times");
        System.out.println("Face 5: " + fiveCount + " times");
        System.out.println("Face 6: " + sixCount + " times");
    }   
}
