class Demo4 {
    public static void main(String[] args) {

        int[][] jagged = new int[3][];

        jagged[0] = new int[]{11, 22};
        jagged[1] = new int[]{33, 44, 55};
        jagged[2] = new int[]{66};

        for(int i = 0; i < jagged.length; i++) {
            for(int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }

    }
}