# Binance API Java Demo

一个使用 OkHttp 调用 Binance 公共 API 的 Java 示例项目。

## 功能
- 调用 Binance 公共行情接口 `/api/v3/ticker/price`
- 查询某个交易对的实时价格（默认 BTCUSDT）

## 使用
```bash
mvn compile exec:java -Dexec.mainClass="com.example.binance.BinanceApiDemo"
```
或直接运行 IDE main 方法。

## 示例输出
```
symbol=BTCUSDT, price=63500.12
```
