import random

# Tartearen mugak eskatu erabiltzaileari
hasiera = int(input("Sartu tartearen hasierako zenbakia: "))
amaiera = int(input("Sartu tartearen amaierako zenbakia: "))

# Ordenagailuak ausazko zenbaki sekretua aukeratu
sekretua = random.randint(hasiera, amaiera)
asmatuta = False

# Erabiltzaileak zenbaki sekretua asmatu arte jarraitu
while not asmatuta:
    proposamena = int(input("Zein zenbaki dela uste duzu? "))

    # Pistak eman proposatutako zenbakiaren arabera
    if proposamena < sekretua:
        print("Nire zenbakia handiagoa da.")
    elif proposamena > sekretua:
        print("Nire zenbakia txikiagoa da.")
    else:
        print("Zorionak, Zenbakia asmatu duzu.")
        asmatuta = True