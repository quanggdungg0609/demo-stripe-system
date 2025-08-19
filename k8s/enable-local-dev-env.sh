#!/bin/bash
kubectl apply -f namespace.yaml
skaffold run -p dev-env

kubectl config set-context --current --namespace=demo-stripe-system
