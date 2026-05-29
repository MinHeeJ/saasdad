INSERT INTO cms_folder(folder_code,title,description,parent_folder_code,sort)
VALUES
('root-tech','기술문서','기술 문서 모음','-1',1),
('root-guide','가이드','운영/사용 가이드','-1',2),
('sub-java','Java','Java 하위 문서','root-tech',1),
('sub-react','React','React 하위 문서','root-tech',2)
ON CONFLICT (folder_code) DO NOTHING;

INSERT INTO cms_article(article_code,folder_code,title,content_md,status,published_at,sort)
VALUES
('art-001','root-tech','Spring Boot 시작하기','# Spring Boot
초기 설정 가이드','PUBLISHED',NOW(),1),
('art-002','sub-java','Java 17 문법 정리','# Java 17
record, sealed class','PUBLISHED',NOW(),2),
('art-003','sub-react','React Router v6','# React Router
라우팅 기초','PUBLISHED',NOW(),3),
('art-004','root-guide','초안 문서','# Draft
아직 발행 전','DRAFT',NULL,4)
ON CONFLICT (article_code) DO NOTHING;
