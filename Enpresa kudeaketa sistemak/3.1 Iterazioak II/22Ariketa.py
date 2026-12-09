# Zenbakien batura gordeko duen metagailua hasieratu
batura = 0

# Lehenengo zenbakia eskatu erabiltzaileari
zenbakia = int(input("Sartu zenbaki bat (negatiboa sartzerakoan programa gelditu egingo da). "))

# Zenbaki negatiboa ez den bitartean (0 edo handiagoa bada) jarraitu
while zenbakia >= 0:
    # Uneko zenbakia baturari gehitu
    batura += zenbakia
    # Hurrengo zenbakia eskatu
    zenbakia = int(input("Sartu zenbaki bat (negatiboa sartzerakoan programa gelditu egingo da). "))

# Amaieran, zenbaki negatiboa sartu gabe lortutako batura erakutsi
print(f"Sartutako zenbaki guztien batura: {batura}")
