import random


puntuak_1 = 0
puntuak_2 = 0

# Jokalari bakoitzak dadoa botatzen jarrai dezakeen adierazten duten egoera-aldagaiak
aktibo_1 = True
aktibo_2 = True

# Gutxienez jokalari batek aktibo jarraitzen duen bitartean errepikatu
while aktibo_1 or aktibo_2:
    # jokalariaren txanda, oraindik aktibo badago
    if aktibo_1:
        erabakia = input(f"1. jokalaria (puntuak: {puntuak_1}) - Dadoa bota nahi duzu? (b/e): ")
        # .lower() erabiltzen da 'B' eta 'b' berdin tratatzeko
        if erabakia.lower() == "b":
            emaitza = random.randint(1, 6)  # 1etik 6ra bitarteko ausazko jaurtiketa
            puntuak_1 += emaitza  # Lortutako puntua metagailuan gehitu
            print(f"  1. jokalariari {emaitza} atera zaio (guztira: {puntuak_1}).")
        else:
            # Ez badu jarraitu nahi, ez da aktibo egongo hurrengo txandetan
            aktibo_1 = False
            print("  1. jokalariak jaurtiketak amaitu ditu.")

    # jokalariaren txanda, oraindik aktibo badago (1.ak utzi badu ere jarrai dezake)
    if aktibo_2:
        erabakia = input(f"2. jokalaria (puntuak: {puntuak_2}) - Dadoa bota nahi duzu? (b/e): ")
        if erabakia.lower() == "b":
            emaitza = random.randint(1, 6)
            puntuak_2 += emaitza
            print(f"  2. jokalariari {emaitza} atera zaio (guztira: {puntuak_2}).")
        else:
            aktibo_2 = False
            print("  2. jokalariak jaurtiketak amaitu ditu.")

# Bi jokalariek amaitutakoan, azken puntuazioak erakutsi
print(f"\nPuntuazioak -> 1. jokalaria: {puntuak_1} | 2. jokalaria: {puntuak_2}")

# Puntuazio altuena duena irabazle izendatu (edo berdinketa adierazi)
if puntuak_1 > puntuak_2:
    print("1. jokalaria da irabazlea")
elif puntuak_2 > puntuak_1:
    print("2. jokalaria da irabazlea")
else:
    print("Berdinketa izan da")