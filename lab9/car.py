##################################################################################
# Copyright (c) 2025 Student
# Лабораторна робота №9 – Базовий клас Машина
##################################################################################

class Car:
  
    car_count = 0

    def __init__(self, brand: str, model: str, year: int, max_speed: int):
        """Конструктор класу Машина"""
        self._brand = brand         
        self._model = model
        self._year = year
        self._max_speed = max_speed
        self.__speed = 0             
        Car.car_count += 1

    def accelerate(self, value: int):
        """Збільшує швидкість машини"""
        self.__speed += value
        if self.__speed > self._max_speed:
            self.__speed = self._max_speed
        print(f"{self._brand} {self._model} прискорилась до {self.__speed} км/год")

    def brake(self, value: int):
        """Гальмує машину"""
        self.__speed -= value
        if self.__speed < 0:
            self.__speed = 0
        print(f"{self._brand} {self._model} сповільнилась до {self.__speed} км/год")

    def get_speed(self):
        """Повертає поточну швидкість"""
        return self.__speed

    def info(self):
        """Виводить основну інформацію про машину"""
        print(f"Марка: {self._brand}, Модель: {self._model}, Рік: {self._year}, Макс. швидкість: {self._max_speed} км/год")

    @staticmethod
    def get_car_count():
        """Повертає кількість створених машин"""
        return Car.car_count
