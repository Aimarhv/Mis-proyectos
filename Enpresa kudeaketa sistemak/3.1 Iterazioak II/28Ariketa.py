import random

puntuak = 0
jarraitu = "b"

# Jaurtiketa bakoitzeko emaitza metagailuan gehitu
while jarraitu.lower() == "b":
    emaitza = random.randint(1, 6)
    puntuak += emaitza
    print(f"Atera den zenbakia: {emaitza} | Uneko puntuak: {puntuak}")
    jarraitu = input("Beste jaurtiketa bat egin nahi duzu? (b/e): ")

print(f"Guztira lortutako puntuak: {puntuak}")