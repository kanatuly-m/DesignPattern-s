public class Demo {
    public static void main(String[] args) {
        House house1 = new House.Builder(2, 5)
                .garage(true)
                .garden(true)
                .roofType("Gable roof")
                .address("Astana, Main Street 10")
                .build();

        House house2 = new House.Builder(1, 2).build();

        System.out.println(house1);
        System.out.println(house2);
    }
}
