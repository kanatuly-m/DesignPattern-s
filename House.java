public class House {
    private final int floors;
    private final int rooms;
    private final boolean garage;
    private final boolean garden;
    private final String roofType;
    private final String address;

    private House(Builder builder) {
        this.floors = builder.floors;
        this.rooms = builder.rooms;
        this.garage = builder.garage;
        this.garden = builder.garden;
        this.roofType = builder.roofType;
        this.address = builder.address;
    }

    @Override
    public String toString() {
        return "House{" +
                "floors=" + floors +
                ", rooms=" + rooms +
                ", garage=" + garage +
                ", garden=" + garden +
                ", roofType='" + roofType + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public static class Builder {
        private final int floors;
        private final int rooms;
        private boolean garage = false;
        private boolean garden = false;
        private String roofType = "standard";
        private String address = "unspecified";

        public Builder(int floors, int rooms) {
            if (floors <= 0 || rooms <= 0) {
                throw new IllegalArgumentException("Floors and rooms must be positive");
            }
            this.floors = floors;
            this.rooms = rooms;
        }

        public Builder garage(boolean value) {
            this.garage = value;
            return this;
        }

        public Builder garden(boolean value) {
            this.garden = value;
            return this;
        }

        public Builder roofType(String value) {
            this.roofType = value;
            return this;
        }

        public Builder address(String value) {
            this.address = value;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
}
