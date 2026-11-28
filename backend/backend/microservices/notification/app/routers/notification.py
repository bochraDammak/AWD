"""Notification routes: /api/notifications/..."""
from fastapi import APIRouter

from app.schemas import HelloResponse

router = APIRouter(prefix="/api/notifications", tags=["Notifications"])


@router.get(
    "/hello",
    response_model=HelloResponse,
    summary="Hello from the notification microservice",
    description="Checks that the microservice is up and returns a greeting message.",
)
def hello() -> HelloResponse:
    return HelloResponse(message="hello I'm microservice notification")