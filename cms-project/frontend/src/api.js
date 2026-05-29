const BASE='/api';
async function request(method,path,body){
  const res=await fetch(BASE+path,{method,headers:{'Content-Type':'application/json'},body:body?JSON.stringify(body):undefined});
  const json=await res.json();
  if(json.code!==200) throw new Error(json.message||'request failed');
  return json.data;
}
export const folderApi={
  getRoot:(portalMode=false)=>request('GET',`/folders/root?portalMode=${portalMode}`),
  getChildren:(code,portalMode=false)=>request('GET',`/folders/${code}/children?portalMode=${portalMode}`),
  create:(dto)=>request('POST','/folders',dto),update:(dto)=>request('PUT','/folders',dto),delete:(code)=>request('DELETE',`/folders/${code}`)
};
export const articleApi={
  get:(code)=>request('GET',`/articles/${code}`),create:(dto)=>request('POST','/articles',dto),update:(dto)=>request('PUT','/articles',dto),
  publish:(code)=>request('PUT',`/articles/${code}/publish`),offline:(code)=>request('PUT',`/articles/${code}/offline`),delete:(code)=>request('DELETE',`/articles/${code}`)
};
