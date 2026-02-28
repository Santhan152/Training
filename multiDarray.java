class Demo3 {
    public static void main(String[] args) {

        int[][][] data = new int[1][2][2];

        data[0][0][0] = 5;
        data[0][0][1] = 10;
        data[0][1][0] = 15;
        data[0][1][1] = 20;

        System.out.println("Value: " + data[0][1][0]);

    }
}