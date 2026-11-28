"""Pydantic schemas: they validate data AND generate the Swagger documentation."""
from pydantic import BaseModel, Field


class HelloResponse(BaseModel):
    message: str = Field(..., examples=["hello I'm microservice notification"])
