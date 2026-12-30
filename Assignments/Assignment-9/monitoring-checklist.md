# Production Monitoring Checklist

## 1. Availability
- [ ] Monitor application health endpoint.
- [ ] Check server uptime.
- [ ] Configure alerts for application downtime.

## 2. Latency
- [ ] Monitor average API response time.
- [ ] Track slow API requests.
- [ ] Set alerts for high response times.

## 3. Errors
- [ ] Monitor HTTP 4xx and 5xx responses.
- [ ] Track application exceptions.
- [ ] Monitor database connection failures.
- [ ] Configure alerts for increasing error rates.

## 4. Resource Usage
- [ ] Monitor CPU usage.
- [ ] Monitor memory and JVM heap usage.
- [ ] Monitor disk space.
- [ ] Monitor database connection pool usage.

## 5. Logging and Security
- [ ] Include correlation IDs in diagnostic logs.
- [ ] Never log passwords, tokens, or secrets.
- [ ] Avoid unnecessary personal information.
- [ ] Review logs regularly.