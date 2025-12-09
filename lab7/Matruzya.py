import sys

def main():
    try:
        n = int(input("Введіть розмір квадратної матриці: "))
        filler = input("Введіть символ-заповнювач: ")

        if len(filler) == 0:
            print("Помилка: не введено символ-заповнювач!")
            sys.exit(1)
        elif len(filler) > 1:
            print("Помилка: потрібно ввести лише один символ!")
            sys.exit(1)

        ch = filler[0]

        arr = [[" " for _ in range(n)] for _ in range(n)]

        for i in range(n):
            for j in range(n):
                if (i <= j and i <= n - j - 1) or (i >= j and i >= n - j - 1):
                    arr[i][j] = ch

        print("\nСформована матриця:")
        with open("MyFile.txt", "w", encoding="utf-8") as fout:
            for i in range(n):
                for j in range(n):
                    print(arr[i][j], end=" ")
                    fout.write(arr[i][j] + " ")
                print()
                fout.write("\n")

        print("\nРезультат записано у файл MyFile.txt")

    except ValueError:
        print("Помилка: розмір матриці має бути цілим числом!")
        sys.exit(1)

if __name__ == "__main__":
    main()
