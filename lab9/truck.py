##################################################################################
# Copyright (c) 2025 Student
# Лабораторна робота №9 – Похідний клас ВантажнаМашина
##################################################################################

from car import Car

class Truck(Car):

    def __init__(self, brand: str, model: str, year: int, max_speed: int, capacity: int):
        """
        Конструктор вантажної машини.
        :param capacity: вантажопідйомність у кг
        """
        super().__init__(brand, model, year, max_speed)
        self.__capacity = capacity
        self.__cargo = 0 

    def load_cargo(self, weight: int):
        """Завантажити вантаж"""
        if self.__cargo + weight > self.__capacity:
            print("Перевищення вантажопідйомності! Неможливо завантажити.")
        else:
            self.__cargo += weight
            print(f"Завантажено {weight} кг. Поточний вантаж: {self.__cargo} кг")

    def unload_cargo(self, weight: int):
        """Розвантажити вантаж"""
        if weight > self.__cargo:
            print("Немає стільки вантажу для розвантаження.")
        else:
            self.__cargo -= weight
            print(f"Розвантажено {weight} кг. Поточний вантаж: {self.__cargo} кг")

    def info(self):
        """Перевизначення методу info() для вантажної машини"""
        super().info()
        print(f"Вантажопідйомність: {self.__capacity} кг, Поточний вантаж: {self.__cargo} кг")
