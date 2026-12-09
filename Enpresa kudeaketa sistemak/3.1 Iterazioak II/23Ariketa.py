# Baturaren muga izango den zenbaki positiboa eskatu
muga = int(input("Sartu baturaren muga (zenbaki positibo bat): "))

# Lortutako batura gordeko duen metagailua hasieratu
batura = 0

# Baturak muga gainditzen ez duen bitartean zenbakiak eskatu eta batu
while batura <= muga:
    zenbakia = int(input("Sartu zenbaki bat: "))
    batura += zenbakia

# Amaieran, lortutako batura erakutsi
print(f"Lortutako batura: {batura}")