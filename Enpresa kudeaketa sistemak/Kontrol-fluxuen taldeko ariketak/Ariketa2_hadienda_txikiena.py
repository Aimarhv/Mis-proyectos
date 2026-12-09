

zenbakia1 = float(input("Idatzi lehen zenbakia: ").replace(",", "."))
zenbakia2 = float(input("Idatzi bigarren zenbakia: ").replace(",", "."))

# hiru aukera daude: berdinak, lehena txikiagoa edo bigarrena txikiagoa
if zenbakia1 == zenbakia2:
    print("Bi zenbakiak berdinak dira.")
elif zenbakia1 < zenbakia2:
    print("Txikiena", zenbakia1, "da eta handiena", zenbakia2)
else:
    print("Txikiena", zenbakia2, "da eta handiena", zenbakia1)