import random

# Erabiltzaileari hasierako txanpon kopurua eskatu
hasierako_txanponak = int(input("Zenbat txanponekin hasi nahi duzu? "))
txanponak = hasierako_txanponak
jarraitu = "b"

# Txanponak geratzen diren eta jokalariak jarraitu nahi duen bitartean jolastu
while txanponak > 0 and jarraitu.lower() == "s":
    # Jaurtiketa ordaintzeko txanpon bat kendu
    txanponak -= 1

    # Hiru dado jaurti eta pantailan erakutsi
    dado_1 = random.randint(1, 6)
    dado_2 = random.randint(1, 6)
    dado_3 = random.randint(1, 6)
    print(f"Dadoak: {dado_1}, {dado_2}, {dado_3}")

    # Sariak esleitu dadoen emaitzen arabera
    if dado_1 == dado_2 == dado_3:
        saria = 5
        print("Hiru berdin, +5 txanpon.")
    elif dado_1 == dado_2 or dado_1 == dado_3 or dado_2 == dado_3:
        saria = 2
        print("Bi berdin +2 txanpon.")
    else:
        saria = 0
        print("Hiruak desberdinak. Saririk ez.")

    txanponak += saria
    print(f"Geratzen zaizkizun txanponak: {txanponak}")

    # Txanponik geratzen bazaio soilik galdetu jarraitu nahi duen
    if txanponak > 0:
        jarraitu = input("Jolasten jarraitu nahi duzu? (b/e): ")
    else:
        print("Txanponik gabe geratu zara")

# Hasierako eta amaierako txanponen arteko aldea kalkulatu eta erakutsi
aldea = txanponak - hasierako_txanponak
print(f"\nAmaierako txanponak: {txanponak}")
if aldea > 0:
    print(f"Hasierarekin alderatuta {aldea} txanpon irabazi dituzu.")
elif aldea < 0:
    print(f"Hasierarekin alderatuta {-aldea} txanpon galdu dituzu.")
else:
    print("Hasierako txanpon kopuru berarekin zaude.")