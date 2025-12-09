##################################################################################
# Lviv Polytechnic National University
#
# Variant 5: y = 2x / sin(x)
##################################################################################

import os
import struct
import math
import sys
import subprocess   # для зміни прав доступу у Windows


def writeResTxt(fName, result):
    """Запис результату у текстовий файл"""
    with open(fName, 'w', encoding="utf-8") as f:
        f.write(str(result))


def readResTxt(fName):
    """Читання результату з текстового файлу"""
    result = 0.0
    try:
        if os.path.exists(fName):
            with open(fName, 'r', encoding="utf-8") as f:
                result = f.read()
        else:
            raise FileNotFoundError(f"Файл {fName} не знайдено.")
    except FileNotFoundError as e:
        print(e)
    return result


def writeResBin(fName, result):
    """Запис результату у двійковий файл"""
    with open(fName, 'wb') as f:
        f.write(struct.pack('f', result))


def readResBin(fName):
    """Читання результату з двійкового файлу"""
    result = 0.0
    try:
        if os.path.exists(fName):
            with open(fName, 'rb') as f:
                result = struct.unpack('f', f.read())[0]
        else:
            raise FileNotFoundError(f"Файл {fName} не знайдено.")
    except FileNotFoundError as e:
        print(e)
    return result



def calculate(x):
    """Обчислення y = 2x / sin(x)"""
    try:
        if math.sin(x) == 0:
            raise ZeroDivisionError("Ділення на нуль! sin(x) = 0")
        return 2 * x / math.sin(x)
    except ZeroDivisionError as e:
        print(e)
        return None


if __name__ == "__main__":
    try:
        data = float(input("Введіть значення x: "))
        result = calculate(data)
        if result is not None:
            print(f"Результат y = {result}")

        
            writeResTxt("result.txt", result)
            writeResBin("result.bin", result)

            print("Результат із текстового файлу:", readResTxt("result.txt"))
            print("Результат із двійкового файлу:", readResBin("result.bin"))
        else:
            print("Обчислення не виконано через помилку.")
    except ValueError:
        print("Помилка: введене значення не є числом.")
        sys.exit(1)
