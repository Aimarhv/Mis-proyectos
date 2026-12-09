import random

# Hasierako txanpon kopurua eta jokoaren kontrol-aldagaia
txanponak = 1
jarraitu = "b"

# Jokalariak jarraitu nahi duen bitartean errepikatu
while jarraitu.lower() == "s":
    # Jaurtiketa bakoitzeko txanpon bat ordaindu
    txanponak -= 1

    # Hiru dadoak jaurti eta emaitzak erakutsi
    dado_1 = random.randint(1, 6)
    dado_2 = random.randint(1, 6)
    dado_3 = random.randint(1, 6)
    print(f"Dadoak: {dado_1}, {dado_2}, {dado_3}")

    # Emaitzen araberako saria kalkulatu
    if dado_1 == dado_2 == dado_3:
        saria = 5
        print("Hiru berdin! 5 txanpon irabazi dituzu.")
    elif dado_1 == dado_2 or dado_1 == dado_3 or dado_2 == dado_3:
        saria = 2
        print("Bi berdin! 2 txanpon irabazi dituzu.")
    else:
        saria = 0
        print("Hiruak desberdinak. Ez duzu saririk lortu.")

    # Irabazitako saria txanpon kopuruari gehitu
    txanponak += saria
    print(f"Uneko txanpon kopurua: {txanponak}")

    # Berriro jokatu nahi duen galdetu
    jarraitu = input("Berriro jokatu nahi duzu? (b/e): ")

# Jokoa amaitzean guztira dituen txanponak erakutsi
print(f"Jokoa amaitu da. Guztira {txanponak} txanpon dituzu.")