# Tartearen gutxieneko eta gehieneko balioak eskatu
gutxienekoa = int(input("Sartu gutxieneko balioa: "))
gehienekoa = int(input("Sartu gehieneko balioa: "))

# Tarteko zenbakien kontagailua hasieratu
kontagailua = 0

# Lehenengo zenbakia eskatu
zenbakia = int(input("Sartu zenbaki oso bat: "))

# Zenbakia [gutxienekoa, gehienekoa] tartean dagoen bitartean jarraitu
while gutxienekoa <= zenbakia <= gehienekoa:
    kontagailua += 1
    zenbakia = int(input("Sartu beste zenbaki oso bat: "))

# Tartetik kanpo dagoen zenbaki bat sartzean amaitzen da
print(f"Tarte barruan {kontagailua} zenbaki sartu dituzu.")