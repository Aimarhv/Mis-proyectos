
# bi zenbakiak eskatzen ditut (float jarri dut hamartarrak ere onartzeko)
# replace-a komarekin idazten badut ere ondo irakurtzeko da
zenbakia1 = float(input("Idatzi lehen zenbakia: ").replace(",", "."))
zenbakia2 = float(input("Idatzi bigarren zenbakia: ").replace(",", "."))

# batu eta 2rekin zatitu (parentesiak behar dira bestela gaizki egiten du)
batezbestekoa = (zenbakia1 + zenbakia2) / 2


print("Bi zenbakien batez-besteko aritmetikoa:", batezbestekoa)