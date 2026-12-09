def handiena(a, b):
    """Bi zenbakietatik handiena itzultzen du."""
    if a > b:
        return a
    return b


if __name__ == "__main__":
    n1 = float(input("Sartu lehen zenbakia: "))
    n2 = float(input("Sartu bigarren zenbakia: "))
    h = handiena(n1, n2)
    if n1 == n2:
        print("Bi zenbakiak berdinak dira:", h)
    else:
        print("Zenbakirik handiena:", h)
