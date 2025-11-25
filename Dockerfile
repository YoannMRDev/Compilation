FROM openjdk:22-bookworm

RUN apt update
RUN apt-get install -y make python3

COPY Project app

WORKDIR app

ENTRYPOINT ["python3", "Tests/run_dojo.py", "--docker"]