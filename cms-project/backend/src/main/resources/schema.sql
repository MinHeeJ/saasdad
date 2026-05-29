CREATE TABLE IF NOT EXISTS cms_folder (
  id BIGSERIAL PRIMARY KEY,
  folder_code VARCHAR(36) NOT NULL UNIQUE,
  title VARCHAR(200) NOT NULL,
  description TEXT,
  parent_folder_code VARCHAR(36) NOT NULL DEFAULT '-1',
  active BOOLEAN NOT NULL DEFAULT true,
  sort INTEGER NOT NULL DEFAULT 0,
  created_by VARCHAR(100) DEFAULT 'system',
  created_at TIMESTAMP DEFAULT NOW(),
  updated_by VARCHAR(100) DEFAULT 'system',
  updated_at TIMESTAMP DEFAULT NOW(),
  del_flag BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE IF NOT EXISTS cms_article (
  id BIGSERIAL PRIMARY KEY,
  article_code VARCHAR(36) NOT NULL UNIQUE,
  folder_code VARCHAR(36) NOT NULL,
  title VARCHAR(500) NOT NULL,
  content_md TEXT,
  status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
  published_at TIMESTAMP,
  sort INTEGER NOT NULL DEFAULT 0,
  created_by VARCHAR(100) DEFAULT 'system',
  created_at TIMESTAMP DEFAULT NOW(),
  updated_by VARCHAR(100) DEFAULT 'system',
  updated_at TIMESTAMP DEFAULT NOW(),
  del_flag BOOLEAN NOT NULL DEFAULT false
);

CREATE INDEX IF NOT EXISTS idx_folder_parent ON cms_folder(parent_folder_code);
CREATE INDEX IF NOT EXISTS idx_article_folder ON cms_article(folder_code);
CREATE INDEX IF NOT EXISTS idx_article_status ON cms_article(status);
