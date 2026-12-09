import random
import time

# Helburua eskatu eta hasierako denbora gorde
helburua = int(input("Zenbat eragiketa zuzen asmatu behar dituzu? "))
asmatuak = 0
hasiera_denbora = time.time()

# Helburura iritsi arte eragiketak proposatu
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

# Amaierako denbora hartu eta igarotako segundoak kalkulatu
amaiera_denbora = time.time()
iraupena = amaiera_denbora - hasiera_denbora

print(f"\nAriketak osatzeko {iraupena:.2f} segundo behar izan dituzu.")