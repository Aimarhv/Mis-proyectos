import random

# Erabiltzaileari helburua eskatu
helburua = int(input("Zenbat eragiketa zuzen asmatu behar dituzu partida amaitzeko? "))

# Asmatutakoen eta saiakera guztien kontagailuak
asmatuak = 0
saiakerak = 0

# Helburuko erantzun zuzen kopurura iritsi arte errepikatu
while asmatuak < helburua:
    zenb_1 = random.randint(0, 100)
    zenb_2 = random.randint(0, 100)
    eragiketa = random.choice(["+", "-", "*"])

    # Eragiketaren emaitza zuzena kalkulatu
    if eragiketa == "+":
        emaitza_zuzena = zenb_1 + zenb_2
    elif eragiketa == "-":
        emaitza_zuzena = zenb_1 - zenb_2
    else:
        emaitza_zuzena = zenb_1 * zenb_2

    # Erantzuna eskatu eta saiakera kopurua handitu
    erantzuna = int(input(f"Zenbat da {zenb_1} {eragiketa} {zenb_2}? "))
    saiakerak += 1

    # Erantzuna zuzena den egiaztatu
    if erantzuna == emaitza_zuzena:
        asmatuak += 1
        print(f"Zuzena ({asmatuak}/{helburua})")
    else:
        print(f"Okerra. Emaitza zuzena {emaitza_zuzena} zen.")

# Amaieran egindako saiakera kopuru osoa erakutsi
print(f"\nHelburua lortu duzu, Guztira {saiakerak} saiakera egin dituzu.")