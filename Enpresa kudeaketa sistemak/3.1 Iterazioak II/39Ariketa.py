import random
import time

# Partida bakoitzeko helburua eskatu eta errekorra hasieratu
helburua = int(input("Zenbat eragiketa zuzen asmatu behar dituzu partida bakoitzean? "))
denbora_onena = None
jarraitu = "b"

# Jokalariak partida gehiago jokatu nahi dituen bitartean errepikatu
while jarraitu.lower() == "s":
    asmatuak = 0
    # Partida honen kronometroa martxan jarri
    hasiera = time.time()

    while asmatuak < helburua:
        zenb_1 = random.randint(0, 100)
        zenb_2 = random.randint(0, 100)
        eragiketa = random.choice(["+", "-", "*"])

        if eragiketa == "+":
            emaitza_zuzena = zenb_1 + zenb_2
        elif eragiketa == "-":
            emaitza_zuzena = zenb_1 - zenb_2
        else:
            emaitza_zuzena = zenb_1 * zenb_2

        erantzuna = int(input(f"Zenbat da {zenb_1} {eragiketa} {zenb_2}? "))

        if erantzuna == emaitza_zuzena:
            asmatuak += 1
            print(f"Zuzena ({asmatuak}/{helburua})")
        else:
            print(f"Okerra. Emaitza zuzena {emaitza_zuzena} zen.")

    # Partidaren iraupena kalkulatu
    iraupena = time.time() - hasiera
    print(f"Partida honetako denbora: {iraupena:.2f} segundo.")

    # Lehen partida bada edo aurreko errekorra hobetu bada, eguneratu
    if denbora_onena is None or iraupena < denbora_onena:
        denbora_onena = iraupena

    jarraitu = input("Beste partida bat jokatu nahi duzu? (b/e): ")

# Partida guztiak amaitzean denborarik onena erakutsi
print(f"\nLortutako denborarik onena: {denbora_onena:.2f} segundo.")