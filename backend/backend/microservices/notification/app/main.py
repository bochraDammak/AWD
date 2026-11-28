"""Notification microservice - entry point.

Run:  python -m uvicorn app.main:app --reload --port 8084
  or: python -m app.main
"""
import os
from contextlib import asynccontextmanager

from fastapi import FastAPI
import py_eureka_client.eureka_client as eureka_client

from app.routers import notification

PORT = int(os.getenv("PORT", "8084"))
EUREKA_SERVER = os.getenv("EUREKA_SERVER", "http://localhost:8761/eureka")


@asynccontextmanager
async def lifespan(app: FastAPI):
    # Enregistrement auprès d'Eureka avec health_check_url et status_page_url
    await eureka_client.init_async(
        eureka_server=EUREKA_SERVER,
        app_name="NOTIFICATION",
        instance_port=PORT,
        instance_host="127.0.0.1",
        health_check_url=f"http://127.0.0.1:{PORT}/health",
        status_page_url=f"http://127.0.0.1:{PORT}/info",
    )
    yield
    # Arrêt propre du client Eureka à l'extinction
    await eureka_client.stop_async()


app = FastAPI(
    title="Notification Microservice API",
    version="1.0.0",
    description=(
        "Notification microservice (Python / FastAPI, no database). "
        "Only the hello endpoint is implemented; the notification logic is to be developed by students."
    ),
    contact={"name": "Badia Abouhdid"},
    servers=[{"url": f"http://localhost:{PORT}", "description": "Local"}],
    # Same URLs as the other microservices of the project
    docs_url="/swagger-ui",       # Swagger UI
    openapi_url="/v3/api-docs",   # OpenAPI JSON
    redoc_url="/redoc",           # alternative documentation
    lifespan=lifespan,
)

# ---- Health & Info endpoints (Eureka & Observability) ----
@app.get("/health", summary="Health check endpoint")
def health():
    return {"status": "UP"}


@app.get("/info", summary="Info endpoint")
def info():
    return {
        "app": {
            "name": "notification",
            "version": "1.0.0",
            "description": "Microservice de notification (FastAPI)",
        }
    }


app.include_router(notification.router)

if __name__ == "__main__":
    import uvicorn

    uvicorn.run("app.main:app", host="0.0.0.0", port=PORT, reload=True)
