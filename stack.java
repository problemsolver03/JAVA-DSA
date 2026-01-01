class Main {

    public static void main(String[] args) {
        System.out.println("Stack!");
    }

    class Stack{
     int[] stackData;
     int top;

    Stack(int size){
        stackData = new int[size];
        top = -1;
    }
}