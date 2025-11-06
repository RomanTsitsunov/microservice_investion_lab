from pymongo import MongoClient

client = MongoClient("mongodb://localhost:27017/")

test_db = client['test']

test_collection = test_db["test-collection"]

test_collection.insert_one({"name": "Vasya", "age": 18})

print(test_db.list_collection_names())

print(test_collection.find_one({"name": "Vasya"}).get("name"))
