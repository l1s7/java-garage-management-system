public class Garage {
    private Car [] cars;
    private int carCount = 0;


    public Garage (int capacity){
        if (capacity <= 0){
            throw new IllegalArgumentException(
                "Unacceptable capacity!"
            );
        }
        this.cars = new Car [capacity];
    }

    public void addCar (Car car){
        if (car == null){
            IO.println("Cannot add a null car!");
        } else if (carCount < cars.length){
            IO.println("Car added!");
            cars[carCount] = car;
            carCount++;
        } else { 
            System.out.println("Garage is full!");
        }
    }

    public void printCars(){
        for (int i = 0; i < carCount; i++){
            IO.println("There's in garage " + cars[i].getBrand());
        }
    }

    public Car findFastest(){
        if (carCount == 0){
            return null;
        }

        Car fastest = cars[0];
        for(int i = 1; i < carCount; i++){
            if(fastest.getSpeed() < cars[i].getSpeed()){
                fastest = cars[i];
            }
        }
        return fastest;
    }

    public void removeCar (String brand){
        int foundIndex = -1;
        for(int i = 0; i < carCount; i++){
            if (cars[i].getBrand().equals(brand)){
                foundIndex = i;
                break;
            }
        }

        if(foundIndex != -1){
            for (int i = foundIndex; i < carCount - 1; i++){
                cars[i] = cars[i+1];
            }
            cars[carCount - 1] = null;
            carCount --;
            IO.println("Car deleted! From parking place #" + (foundIndex + 1));
        } else {
            IO.println("No concidences!");
        }
    }

    public int getCarCount(){
        return carCount;
    }
    


}
    
    

