public class PrintArrayElements {
    static void main(String[] args) {
        int[] marks = {85, 92, 67, 78, 55, 90};
        for(int i = 0; i < marks.length-1; i++){
            System.out.println("Index" + i + " : " + marks[i]);

        }
        System.out.println("Total number of elements : " + marks.length);
    }
}
