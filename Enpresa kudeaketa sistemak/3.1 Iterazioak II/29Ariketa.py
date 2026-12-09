import random

puntuak_1 = 0
puntuak_2 = 0
jarraitu = "b"

# Txanda bakoitzean bi jokalariek dadoa botatzen dute
while jarraitu.lower() == "s":
    dado_1 = random.randint(1, 6)
    dado_2 = random.randint(1, 6)

    puntuak_1 += dado_1
    puntuak_2 += dado_2

    print(f"1. jokalaria: {dado_1} (guztira: {puntuak_1})")
    print(f"2. jokalaria: {dado_2} (guztira: {puntuak_2})")

    jarraitu = input("Beste txanda bat jokatu nahi duzue? (b/e): ")

# Amaierako emaitza eta irabazlea erakutsi
print(f"\nAmaierako puntuazioa -> 1. jokalaria: {puntuak_1} | 2. jokalaria: {puntuak_2}")
if puntuak_1 > puntuak_2:
    print("1. jokalaria da irabazlea!")
elif puntuak_2 > puntuak_1:
    print("2. jokalaria da irabazlea!")
else:
    print("Berdinketa izan da")