from flask import Flask, request, Response
import pandas as pd
import py_eureka_client.eureka_client as eureka_client
from waitress import serve
from pymongo import MongoClient

rest_port = 8081
eureka_client.init(eureka_server="http://localhost:8761/eureka",
                   app_name="flask-eureka-stock-client",
                   instance_port=rest_port)

app = Flask(__name__)


@app.route("/test")
def test():
    return "test"


@app.route("/userStocks/<id_packet>")
def get_user_packet_stocks(id_packet):
    client = MongoClient("mongodb://localhost:27017/")
    test_db = client['test']
    user_stock_collection = test_db["userStock"]
    stocks = []
    cursor = user_stock_collection.find({"userPacketId": id_packet}, {"_id": 0})
    for stock in cursor:
        stocks.append(stock)
    return stocks


@app.route("/create-default/<id_packet>", methods=["POST"])
def create_default(id_packet):
    client = MongoClient("mongodb://localhost:27017/")
    test_db = client['test']
    stock_collection = test_db["stock"]
    user_stock_collection = test_db["userStock"]
    stocks_cursor = stock_collection.find({}, {"_id": 0})
    for stock in stocks_cursor:
        user_stock = {
            "stock": stock,
            "userPacketId": id_packet,
            "value": 0
        }
        user_stock_collection.insert_one(user_stock)
    return Response(status=200)


@app.route("/update-stock", methods=['POST'])
def update_stock():
    stock = request.json
    client = MongoClient("mongodb://localhost:27017/")
    test_db = client['test']
    user_stock_collection = test_db["userStock"]
    user_stock_collection.update_one({"userPacketId": stock.get("userPacketId"), "stock.stockId": stock.get("stock").get("stockId")},
                                     {"$set": { "value": stock.get("value")}})
    return Response(status=200)


if __name__ == "__main__":
    app.run(host='0.0.0.0', port=rest_port)

# _______________________________________________________________________


