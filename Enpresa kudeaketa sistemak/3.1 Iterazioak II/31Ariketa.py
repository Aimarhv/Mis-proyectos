import random


puntuak_1 = 0
puntuak_2 = 0

# Jokalari bakoitzak dadoa botatzen jarrai dezakeen adierazten duten egoera-aldagaiak
aktibo_1 = True
aktibo_2 = True

# Gutxienez jokalari batek aktibo jarraitzen duen bitartean partida errepikatu
while aktibo_1 or aktibo_2:
    # jokalariaren txanda, oraindik aktibo badago
    if aktibo_1:
        erabakia = input(f"1. jokalaria (puntuak: {puntuak_1}) - Dadoa bota nahi duzu? (b/e): ")
        # .lower() bidez 'B' eta 'b' berdin hartzen dira
        if erabakia.lower() == "b":
            emaitza = random.randint(1, 6)  # 1etik 6ra bitarteko ausazko zenbakia sortu
            puntuak_1 += emaitza  # Lortutako puntua metagailuan gehitu
            print(f"  1. jokalariari {emaitza} atera zaio (guztira: {puntuak_1}).")

            # 20 puntu gaindituz gero (20 baino handiagoa bada), jokalaria automatikoki gelditzen da
            if puntuak_1 > 20:
                print("  1. jokalariak 20 puntu gainditu ditu!")
                aktibo_1 = False
        else:
            # Ez badu jarraitu nahi, txandak amaitutzat ematen ditu
            aktibo_1 = False

    #  jokalariaren txanda, oraindik aktibo badago
    if aktibo_2:
        erabakia = input(f"2. jokalaria (puntuak: {puntuak_2}) - Dadoa bota nahi duzu? (b/e): ")
        if erabakia.lower() == "b":
            emaitza = random.randint(1, 6)  # 1etik 6ra bitarteko ausazko zenbakia sortu
            puntuak_2 += emaitza  # Lortutako puntua metagailuan gehitu
            print(f"  2. jokalariari {emaitza} atera zaio (guztira: {puntuak_2}).")

            # 20 puntu gaindituz gero, 2. jokalaria ere automatikoki gelditzen da
            if puntuak_2 > 20:
                print("  2. jokalariak 20 puntu gainditu ditu!")
                aktibo_2 = False
        else:
            # Ez badu jarraitu nahi, txandak amaitutzat ematen ditu
            aktibo_2 = False

# Partida amaitzean, bi jokalarien azken puntuazioak erakutsi
print(f"\nPuntuazioak -> 1. jokalaria: {puntuak_1} | 2. jokalaria: {puntuak_2}")

# Jokalari bakoitzaren puntuazioa baliozkoa den (<= 20) egiaztatzeko aldagai boolearrak
baliozkoa_1 = puntuak_1 <= 20
baliozkoa_2 = puntuak_2 <= 20

# Irabazlea erabakitzeko baldintzak, 20 puntuko muga kontuan hartuta
if not baliozkoa_1 and not baliozkoa_2:
    # Biak pasatu badira, inork ez du irabazten
    print("Bi jokalariek 20 puntu gainditu dituzte. Ez dago irabazlerik.")
elif baliozkoa_1 and not baliozkoa_2:
    # 1.ak ez du gainditu eta 2.ak bai -> 1.a irabazle
    print("1. jokalaria da irabazlea!")
elif baliozkoa_2 and not baliozkoa_1:
    # 2.ak ez du gainditu eta 1.ak bai -> 2.a irabazle
    print("2. jokalaria da irabazlea!")
else:
    # Biak baliozkoak badira (<= 20), puntu gehien duenak irabazten du
    if puntuak_1 > puntuak_2:
        print("1. jokalaria da irabazlea")
    elif puntuak_2 > puntuak_1:
        print("2. jokalaria da irabazlea")
    else:
        print("Berdinketa izan da")