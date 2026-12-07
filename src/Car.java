public class Car {
        private int howManyPeople;
        private int gear;
        private int speed;
        private String brand;
        private int HP;
        private String color;


        public Car (int howManyPeople, int gear, int speed, String brand, int HP, String color) {
            this.howManyPeople = howManyPeople;
            this.HP = HP;
            this.brand = brand;
            this.gear = gear;
            this.speed = speed;
            this.color = color;
        }

        public int getSpeed (){
            return speed;
        }
        
        public int getGear (){
            return gear;
        }

        public void setSpeed (int newValue){
            speed = newValue;
        }

        public void setGear (int newValue){
            gear = newValue;
        }

        public int getHowManyPeople(){
            return howManyPeople;
        }

        public void friendsHouse(int decrement){
            howManyPeople -= decrement;
        }

        public void setHP(int newValue){
            HP = newValue;
        }

        public int getHP() {
            return HP;
        }

        public void setBrand (String newValue){
            brand = newValue;
        }

        public String getBrand() {
            return brand;
        }

        public void setColor (String newValue){
            color = newValue;
        }

        public String getColor() {
            return color;
        }

    }

