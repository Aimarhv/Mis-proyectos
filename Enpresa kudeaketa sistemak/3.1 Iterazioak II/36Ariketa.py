import random

# Asmatutako eragiketen kontagailua
asmatuak = 0

# Bost eragiketa zuzen asmatu arte jarraitu
while asmatuak < 5:
    # 0 eta 100 arteko bi zenbaki eta eragiketa mota ausaz aukeratu
    zenb_1 = random.randint(0, 100)
    zenb_2 = random.randint(0, 100)
    eragiketa = random.choice(["+", "-", "*"])

    # Emaitza zuzena kalkulatu aukeratutako ikurraren arabera
    if eragiketa == "+":
        emaitza_zuzena = zenb_1 + zenb_2
    elif eragiketa == "-":
        emaitza_zuzena = zenb_1 - zenb_2
    else:
        emaitza_zuzena = zenb_1 * zenb_2

    # Erabiltzailearen erantzuna eskatu eta egiaztatu
    erantzuna = int(input(f"Zenbat da {zenb_1} {eragiketa} {zenb_2}? "))

    if erantzuna == emaitza_zuzena:
        asmatuak += 1
        print(f"Zuzena ({asmatuak}/5)")
    else:
        print(f"Okerra. Emaitza zuzena {emaitza_zuzena} zen.")

print("Zorionak, 5 eragiketa zuzen asmatu dituzu.")