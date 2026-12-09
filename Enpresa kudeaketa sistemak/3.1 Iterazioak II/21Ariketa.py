helburua = int(input("Zenbat zenbaki positibo sartu nahi dituzu"))

# Zenbaki positiboen kontagailua hasieratu
positiboak = 0

# Helburuko zenbaki positibo kopurura iritsi arte errepikatu
while positiboak < helburua:
    # Zenbaki oso bat eskatu erabiltzaileari
    zenbakia = int(input("Sartu zenbaki bat: "))

    # 0 baino handiagoa bada soilik zenbatzen da positibotzat
    if zenbakia > 0:
        positiboak += 1

# Amaieran, lortutako emaitza erakutsi
print(f"{helburua} zenbaki positibo sartu dituzu.")

