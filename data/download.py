import yfinance as yf
from pathlib import Path

folder = Path(__file__).resolve().parent
symbols = ["AAPL", "MSFT", "NVDA", "TSLA", "GOOGL"]

for symbol in symbols:
    data = yf.Ticker(symbol).history(
        period="10y",
        interval="1d",
        auto_adjust=True
    )
    data = data[["Close"]].dropna()
    data.index = data.index.strftime("%Y-%m-%d")
    data.index.name = "Date"
    data.to_csv(folder / f"{symbol}.csv")
    print(symbol, len(data), "records downloaded")