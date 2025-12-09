from truck import Truck
if __name__ == "__main__":

    truck = Truck("Volvo", "FH16", 2022, 180, 20000)
    truck.info()
    truck.load_cargo(5000)
    truck.accelerate(60)
    truck.brake(20)
    truck.unload_cargo(2000)
    truck.info()

    print(f"Кількість створених машин: {truck.get_car_count()}")
