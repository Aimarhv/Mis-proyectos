import random

jarraitu = "b"

# Erabiltzaileak dadoa bota nahi duen bitartean errepikatu
while jarraitu.lower() == "b":
    emaitza = random.randint(1, 6)
    print(f"Dadoaren emaitza: {emaitza}")
    jarraitu = input("Dadoa berriro bota nahi duzu? (b/e): ")

print("Jokoa amaitu da.")