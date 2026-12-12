## Automated CI/CD Pipeline

This application uses GitHub Actions to automatically
build and test code, publish Docker images to GHCR,
and deploy successful updates to Render.

Pull requests are tested before merging into main.
Production deployments occur after successful pushes
to the main branch.
